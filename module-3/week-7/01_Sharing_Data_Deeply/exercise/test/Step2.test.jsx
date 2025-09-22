import { beforeEach, describe, expect, test, vi } from "vitest";
import { render, screen, cleanup, fireEvent } from "@testing-library/react";
import "@testing-library/jest-dom";
import { UserContext } from "../src/context/UserContext";
import LoginView from "../src/views/LoginView/LoginView";
import { ViewContext } from "../src/context/ViewContext";
import AuthService from "../src/services/AuthService";
import App from "../src/App";


// Mock AuthService
vi.mock("../src/services/AuthService", () => ({
  default: {
    login: vi.fn()
  }
}));

describe("Step Two - LoginView and App", () => {
  beforeEach(() => {
    cleanup();
  });

  test("sets user in UserContext when login is successful", async () => {
    const mockUser = { username: "testuser" };
    const mockToken = "fake-token";
    const setUser = vi.fn();
    const setView = vi.fn();

    // Mock successful login response
    AuthService.login.mockResolvedValue({
      data: { user: mockUser, token: mockToken }
    });

    render(
      <UserContext.Provider value={{ setUser }}>
        <ViewContext.Provider value={{ setView }}>
          <LoginView />
        </ViewContext.Provider>
      </UserContext.Provider>
    );

    fireEvent.change(screen.getByLabelText(/username/i), {
      target: { value: "testuser" }
    });
    fireEvent.change(screen.getByLabelText(/password/i), {
      target: { value: "password" }
    });
    fireEvent.submit(screen.getByRole("button", { name: /sign in/i }));

    await vi.waitFor(() => {
      expect(setUser).toHaveBeenCalledWith(mockUser);
      expect(setView).toHaveBeenCalledWith("MOVIES");
    });
  });

    test("App can destructure a valid setUser function from UserContext", () => {
    // Set up localStorage as App expects in useEffect
    const user = { username: "testuser" };
    localStorage.setItem("user", JSON.stringify(user));
    localStorage.setItem("token", "testtoken");

    // Provide a mock setUser fn
    const setUser = vi.fn();

    // Render App with a custom UserContext.Provider which passes the mock setUser fn
    expect(() => {
      render(
        <UserContext.Provider value={{ setUser }}>
          <App />
        </UserContext.Provider>
      );
    }).not.toThrow();

    // Checks that setUser has been called with the user from localStorage
    expect(setUser).toHaveBeenCalledWith(user);
  });
});
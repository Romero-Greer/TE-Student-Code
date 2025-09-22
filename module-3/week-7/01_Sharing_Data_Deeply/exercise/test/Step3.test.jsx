import { beforeEach, describe, expect, test, vi } from "vitest";
import { render, screen, cleanup } from "@testing-library/react";
import "@testing-library/jest-dom";
import Nav from "../src/components/Nav/Nav";
import { UserContext } from "../src/context/UserContext";
import { ViewContext } from "../src/context/ViewContext";
import UserProvider from "../src/context/UserProvider";

// Mock AuthService
vi.mock("../src/services/AuthService", () => ({
  default: {
    login: vi.fn()
  }
}));

describe("Step Three - Nav", () => {
  beforeEach(() => {
    cleanup();
  });
  const testUser = {
    id: 1,
    username: "test_user",
  };

  function testIfIsLoggedInIsRedefined() {
    const navContents = Nav.toString();
    if (!navContents.includes("isLoggedIn")) {
      expect(navContents, "Nav must define isLoggedIn").toContain("isLoggedIn");
    }
    if (navContents.includes("isLoggedIn = false")) {
      expect(
        navContents,
        "Nav must set isLoggedIn based on if user is logged in or not"
      ).not.toContain("isLoggedIn = false");
    }
  }

  test('Show "My Likes" and "Logout" for logged in user', () => {
    testIfIsLoggedInIsRedefined();

    // test with user context, expect My Likes and Logout to be visible and Login to be hidden
    render(
      <UserContext.Provider value={testUser}>
        <Nav />
      </UserContext.Provider>
    );

    const navElement = screen.getByRole("navigation");
    expect(navElement).toBeDefined();

    expect(screen.getByText("My Likes")).toBeDefined();
    expect(screen.getByText("Logout")).toBeDefined();
    expect(screen.queryByText("Login")).toBeNull();
  });

  test('Show "Login" for no logged in user', () => {
    testIfIsLoggedInIsRedefined();

    // test without user context, expect Login to be visible and My Likes and Logout to be hidden
    render(
      <UserProvider>
        <Nav />
      </UserProvider>
    );

    const navElement = screen.getByRole("navigation");
    expect(navElement).toBeDefined();

    expect(screen.queryByText("My Likes")).toBeNull();
    expect(screen.queryByText("Logout")).toBeNull();
    expect(screen.getByText("Login")).toBeDefined();
  });

  test('Logout button calls setUser with null and setView with "MOVIES"', () => {
    testIfIsLoggedInIsRedefined();

    const setUserMock = vi.fn();
    const setViewMock = vi.fn();

    // Render Nav with mocked user and setUser
    render(
      <UserContext.Provider value={{ user: testUser, setUser: setUserMock }}>
        <ViewContext.Provider value={{ setView: setViewMock }}>
          <Nav />
        </ViewContext.Provider>
      </UserContext.Provider>
    );

    // Click the Logout button
    const logoutButton = screen.getByText("Logout");
    logoutButton.click();

    // Check if setUser was called with null
    expect(setUserMock).toHaveBeenCalledWith(null);
    // Check if setView was called with "MOVIES"
    expect(setViewMock).toHaveBeenCalledWith("MOVIES");
  });
});

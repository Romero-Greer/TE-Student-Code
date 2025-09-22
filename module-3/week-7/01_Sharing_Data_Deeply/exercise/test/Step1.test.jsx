import { beforeEach, describe, expect, test, vi } from "vitest";
import { cleanup } from "@testing-library/react";
import fs from 'fs';
import path from 'path';
import { fileURLToPath } from 'node:url';
import { dirname } from 'node:path';
import * as UserContextFile from "../src/context/UserContext";
import * as UserProviderFile from "../src/context/UserProvider";
import "@testing-library/jest-dom";

const __filename = fileURLToPath(import.meta.url);
const __dirname = dirname(__filename);

describe("Step One - UserContext", () => {
  beforeEach(() => {
    cleanup();
    vi.resetAllMocks();
  });

  test("Should define UserContext", () => {
    const context = UserContextFile.UserContext;
    if (!context) {
      expect(
        context,
        "UserContext not defined in UserContext.jsx"
      ).toBeDefined();
    }

    const consumer = UserContextFile.UserContext?.Consumer;
    if (!consumer) {
      expect(consumer, "UserContext not defined as context").toBeDefined();
    }
  });

  test("UserContext should have a user property and setUser function", () => {
    const context = UserContextFile.UserContext;

    const user = context?.Consumer._context._currentValue.user;
    if (user !== null) {
      expect(
        user,
        "UserContext should have a user property initialized to null"
      ).toBeNull();
    }

    const setUser = context?.Consumer._context._currentValue.setUser;
    if (typeof setUser !== "function") {
      expect(
        setUser,
        "UserContext should have a setUser function"
      ).toBeInstanceOf(Function);
    }
  });

  test("Should define UserProvider", () => {
    const userProvider = UserProviderFile.default;
    expect(
      userProvider,
      "UserProvider not defined in UserProvider.jsx"
    ).toBeDefined();
  });

  test("UserProvider should manage user state, accept children prop, and return UserContext.Provider", () => {
    const userProvider = UserProviderFile.default;

    const userState = userProvider.toString().match(/const\s*\[user,\s*setUser\].*useState\(\w+\)/);
    expect(userState, "UserProvider should use useState for user").toBeTruthy();

    const childrenProp = userProvider.toString().match(/children/);
    expect(childrenProp, "UserProvider should accept children prop").toBeTruthy();

    const returnStatement = userProvider.toString().match(/return.*UserContext\.Provider.*user,\s*setUser.*children/);
    expect(returnStatement, "UserProvider should return UserContext.Provider with user/setUser and children").toBeTruthy();
  });

  test('main.jsx should import UserProvider and wrap App with UserProvider tags', () => {
    const mainPath = path.join(__dirname, '../src/main.jsx');
    const mainContent = fs.readFileSync(mainPath, 'utf-8');

    // Parsing main.jsx to check if UserProvider is imported, <UserProvider> tags exist, and finally that <UserProvider> tags properly wrap <App/>
    expect(mainContent).toContain('import UserProvider')
    expect(mainContent).toContain('<UserProvider>');
    expect(mainContent).toContain('</UserProvider>');
    expect(mainContent).toMatch(/<UserProvider>[\s\S]*?<App\s*\/>[\s\S]*?<\/UserProvider>/);

  });
});

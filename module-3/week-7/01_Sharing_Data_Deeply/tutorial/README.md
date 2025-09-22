# Sharing data deeply tutorial

In this tutorial, you'll add a method for users to swap between dark/light themes by leveraging the **Context** feature of React.

## Setup

Open a terminal at the `tutorial` path. With your terminal working from this directory, run the `npm install` command. This installs any files necessary for your application to run.

You can run the application with the `npm run dev` command in your terminal. You can open the URL it returns to load the application. This becomes useful later on in the tutorial after you've added some content to the application.

This tutorial uses a provided backend server to retrieve quotes. You can find the server application at `resources/api-servers/quote-server`. Ensure the backend server is running while working on this tutorial.

*Tip: you can run the server as you would a typical Java application. The server must be running so that your tutorial project can successfully send requests to it.*

## Step One: ThemeContext

To get started, you'll first need to create a `ThemeContext`. The objective of this is to use the **Context** as a vehicle for sharing, or _providing_, the value of a `theme` state variable to any components that need it. A component can reference this **Context** to understand whether to display dark or light themed visuals.

### **ThemeContext.jsx**

Create a `ThemeContext.jsx` file inside the `src/context` folder.

Add the following code to your newly created `ThemeContext.jsx` file:

```js
import { createContext } from 'react';

export const ThemeContext = createContext({
  theme: 'light',
  setTheme: () => {},
});
```

This creates and exports a basic **Context** variable with a default value of `light`.

Next, you'll want to create a custom **Provider** for `ThemeContext` so that components can request and adjust the `theme` as needed.

### **ThemeProvider.jsx**

Create a `ThemeProvider.jsx` file inside the `src/context` folder.

Add the following code to `ThemeProvider.jsx`:

```js
import { useState } from 'react';
import { ThemeContext } from './ThemeContext';

export default function ThemeProvider({ children }) {
  const [theme, setTheme] = useState('light');

  return (
    <ThemeContext.Provider value={{ theme, setTheme }}>
      {children}
    </ThemeContext.Provider>
  );
}
```

This custom provider allows you to share the `theme` state variable and `setTheme` setter between any `children` components. Notice the `children` prop that `ThemeProvider` accepts, it's a special prop that you can pass to a component function within React to access any child components of a given component.

### **main.jsx**

Navigate to the `main.jsx` file and add the following import for the `ThemeProvider`:

```js
import ThemeProvider from './context/ThemeProvider';
```

To implement the **Provider**, update the `createRoot` function in `main.jsx` to include the following code:

```js
createRoot(document.getElementById('root')).render(
  <StrictMode>
    <ThemeProvider>
      <App />
    </ThemeProvider>
  </StrictMode>,
);
```

With this change, any components within the scope of the opening and closing tags of the `<ThemeProvider>` now have the ability to request, or ***consume***, the `theme` and `setTheme` values that you assigned earlier in `ThemeProvider.jsx`.

Now that your `<ThemeProvider>` is essentially broadcasting the `theme` and `setTheme` values to the `App` and any components contained within, you can begin to create features that require those values to behave properly.

### **ThemeControl.jsx**

Now that all of the necessary groundwork is complete, you can create a component that acts as the toggle button for the theme of the application. You can then install that component anywhere in your application where you'd like the user to be able to update the theme.

Create a `ThemeControl` folder in `src/components`, and then create both a `ThemeControl.jsx` file and a `ThemeControl.module.css` file inside of that new folder.

Add the following code to `ThemeControl.jsx`:

```js
import { useContext } from 'react';
import { ThemeContext } from '../../context/ThemeContext';
import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import styles from './ThemeControl.module.css';

export default function ThemeControl() {
  const { theme, setTheme } = useContext(ThemeContext);
  const controlButtonThemed = theme === 'light' ? styles.controlButtonLight : styles.controlButtonDark;

  function handleThemeChange() {
    document.body.className = theme === 'light' ? 'dark-mode' : 'light-mode';
    setTheme(theme === 'light' ? 'dark' : 'light');
  }

  return (
    <div>
      <button
        className={`${styles.controlButton} ${controlButtonThemed}`}
        onClick={handleThemeChange}
      >
        <FontAwesomeIcon className={controlButtonThemed} icon={`fa-solid ${theme === 'light' ? 'fa-sun' : 'fa-moon'}`} />
      </button>
    </div>
  );
}
```

Take a moment to examine the component code. The objective of this component is to provide a modular button that you can install anywhere in your project to add a theme toggling capability. An important detail to note is the destructuring of `{ theme, setTheme }`. These originate from `ThemeProvider`—these values are now accessible to this component because it's one of the `{ children }` of the `ThemeProvider`.

The `handleThemeChange()` function assigns a `light-mode` or `dark-mode` class to the `body` element of the document based on the value of the `theme` state variable. This statement runs whenever a user clicks the theme control button. It's important to remember here that this component is using the 'old' value for `theme` when this function runs, because the component hasn't re-rendered yet. That's why the `document.body.className` assignment assigns the opposite styling based on the current value of `theme`—when everything re-renders, the styling correctly matches up.

Add the following code to `ThemeControl.module.css` for styling:

```CSS
.control-button {
  height: 2.5rem;
  width: 3rem;
  font-size: 1rem;
  border-radius: 5px;
  cursor: pointer;
  border: 0;
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 10px;
}

.control-button-light {
  background-color: #333333;
  color: #ffffff;
}

.control-button-dark {
  background-color: #ffffff;
  color: #333333;
}
```

### **AppHeader.jsx**

Now that the `ThemeControl` component is complete, it's ready for installation in your application. In this project, you'll place it in the `AppHeader`.

Open `AppHeader.jsx`.

Replace the existing `AppHeader` code with the following:

```js
import { useContext } from 'react';
import { ThemeContext } from '../../context/ThemeContext';
import ThemeControl from '../ThemeControl/ThemeControl';

import styles from './AppHeader.module.css';

export default function AppHeader() {
  const { theme } = useContext(ThemeContext);
  const appTitleThemed = theme === 'light' ? styles.appTitleLight : styles.appTitleDark;

  return (
    <header className={styles.appHeader}>
      <h1 className={`${styles.appTitle} ${appTitleThemed}`}>Random Quote Generator</h1>
      <div className={styles.controlContainer}>
        <ThemeControl />
      </div>
    </header>
  );
}
```

Now your `AppHeader` includes a button which toggles the `theme` of the application. The `AppHeader` now also reacts and styles itself according to the value of the `theme` state variable which it receives as **Context** from the `<ThemeProvider>`.

## Step Two: Adding theme reactivity

The application now has a way to keep track of the current `theme` and can both share and manipulate that value throughout the application. To finalize the `theme` feature, you'll just need to adjust the styling of `Quote.jsx` to use the appropriate CSS rules based on the current value of `theme`.

### **Quote.jsx**

Navigate to `Quote.jsx` and replace the existing code with the following:

```js
import { useContext } from 'react';
import { ThemeContext } from '../../context/ThemeContext';
import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import styles from './Quote.module.css';

export default function Quote({ quote, onRefresh }) {
  const { theme } = useContext(ThemeContext);
  const quoteThemed = theme === 'light' ? styles.quoteLight : styles.quoteDark;

  return (
    <div className={`${styles.quote} ${quoteThemed}`}>
      <p>{quote.text}</p>
      <p className={styles.author}>
        <em>{quote.author}</em>
      </p>
      <FontAwesomeIcon
        className={styles.iconRefresh}
        onClick={onRefresh}
        icon="fa-solid fa-refresh"
        title="Get new quote"
      />
    </div>
  );
}
```

This update to `Quote.jsx` adds two new variables—`theme` and `quoteThemed`. Like with the change to `AppHeader`, this change gets the value of `theme` from `<ThemeProvider>` and chooses a style based on that value. The `quoteThemed` variable uses a ternary operator to determine whether `quoteThemed` receives a value of `styles.quoteLight` or `styles.quoteDark`. That value is then applied as a CSS class to the `<div>` element in the `return` statement so that it uses the appropriate styling based on the current `theme`.

With these changes, the `theme` feature is now complete. You can now toggle between light and dark modes and your application styles itself appropriately.

After completing the tutorial, this is the expected final result:

![Tutorial Complete](img/tutorial-complete.png)

If you have any questions or would like to know more about any of the topics covered in this tutorial, make sure to reach out to your instructor.

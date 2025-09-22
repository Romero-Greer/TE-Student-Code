# Sharing Data Deeply exercise

The Favorite Movies App returns!

In this exercise you'll revisit a familiar React application to make a few key changes:

* Implement a **Context** object and custom **Provider** to allow the application to *react* to the authentication status of users
* Use **Axios** to communicate with your backend server for data handling

## Getting started

Open this folder in Visual Studio Code. Open a new Terminal pane and run `npm install` to install the dependencies.

As you work on each step, you can verify that you've completed requirements correctly by running the unit tests with the `npm run test` command.

It's a good idea to also run `npm run dev` so you can run and view the application in the browser and observe the changes you're making. It might be easier to notice something wrong before running the tests.

When you complete this exercise, you'll have an application that looks like:

![Completed Project](./completed-project.png)

Take a moment to explore the starting code, particularly in:

* `src/App.jsx`
* `src/components/Nav/Nav.jsx`
* `src/components/MovieTable/MovieTable.jsx`
* `src/views/MoviesView/MoviesView.jsx`
* `src/context/UserContext.jsx` (empty)
* `src/context/UserProvider.jsx` (empty)
* `src/services/MovieService.js`

**You'll be working with these files primarily.**

This exercise communicates with a (provided) backend server and database to handle user authentication and movie data. You can find the server application at `resources/api-servers/favorite-movies-server`.

*Tip: you can run the server as you would a typical Java application. The server must be running so that your exercise can successfully send requests to it.*

In the previous Favorite Movies application exercise, the `MovieService` provided data to your application which it stored in the service itself as an array. This was a *hard-coded* solution. This time, your service uses **Axios** to both send and retrieve data through the backend server which in turn allows data to persist by way of the `FavoriteMoviesDB`.

## Step One: Implement `UserContext`

To begin sharing user data throughout the application, there are a few objectives to complete:

1. In `UserContext.jsx`, define a `UserContext` object. Set the default value for the `user` property to `null` and use a placeholder function for the value of `setUser`. Export it as `UserContext`.
2. In `UserProvider.jsx`, define a custom **Provider** for `UserContext` that shares the `user` and `setUser` values.
3. In `main.jsx`, import your `UserProvider` and wrap the `App` component with it to provide `user` context data throughout the application.

The tests labeled "Step One - UserContext" now pass after completing this step. The changes made to your application in this step aren't immediately noticeable, but lay the groundwork for the features you'll work on in the next steps.

## Step Two: Complete `LoginView.jsx` and `App.jsx`

With `UserContext` now provided throughout your application, you can begin designing features that take advantage of this. In this step, you'll make changes to `LoginView` and `App` that allow these components to populate the `UserContext` with `user` data when appropriate. The first change you'll make in `LoginView` allows your application to respond immediately when a user logs in.

Currently, `user` data is only saved to `localStorage`. This has its uses, one of which you'll see shortly, but can be difficult to work with asynchronously across multiple components. `UserContext` however, can accomplish this.

Now that your application has `UserContext` implemented, you can update the `LoginView` to populate the `user` held in **Context** so that your entire application can respond when a user logs in.

In **LoginView.jsx**:

1. Import your `UserContext`.
2. In the `LoginView` function body, use the `useContext` Hook to destructure the `setUser` value.
3. Find the `handleSubmit()` function in the `LoginView`.
4. Follow the instructions mentioned in the **TODO** comment to complete the function.

Currently, the `useEffect` Hook in `App.jsx` contains variables for `user` and `token` that populate when it finds that data held in `localStorage`. It assigns the `token` to the **Axios** authorization header so that the backend server can validate it when received. `localStorage` isn't cleared on page refresh like **Context**, so checking for pre-existing data in this way can be a useful way to re-populate **Context** data that may have been accidentally cleared on page refresh.

You'll now update the `useEffect` Hook to update `user` data in **Context** if `user` data exists in `localStorage`.

In **App.jsx**:

1. Import the `useContext` Hook and your `UserContext`.
2. Destructure the `setUser` function from `UserContext`.
3. Find the **TODO** comment in the `useEffect` Hook. Below the comment, call `setUser` to assign the `user` object to context.

The `useEffect` Hook in `App` now properly populates the `UserContext` when it finds pre-existing `user` data in `localStorage`. This prevents users from accidentally logging out by refreshing the page.

The tests labeled "Step Two - LoginView and App" now pass after completing this step.

## Step Three: Use the provided context in `Nav.jsx`

Now that you're *providing* the `user` throughout your application and properly populating the `UserContext` when a user logs in, you're ready to make your `Nav` reactive. You'll now set the `Nav` component up so that it shows either a link for "Login" when unauthenticated, or links for "Likes" and "Logout" when authenticated.

In **Nav.jsx**:

1. Import your `UserContext`.
2. In the `Nav` function body, use the `useContext` Hook to destructure the `user` and `setUser` values.
3. Take a look at the `isLoggedIn` variable. Currently it's *hard-coded* to false. If you examine the JSX return statement, you'll notice that there is a ternary operator which shows the Likes and Logout links if `isLoggedIn` is *true*, and shows a Login link if `isLoggedIn` is *false*. Remove the hard-coded false value from `isLoggedIn` and replace it with a statement that checks to see if your `user` variable isn't null. This allows the ternary operator to react properly to the state of your user.
4. Complete the `handleLogout()` function by following the outlined steps in the **TODO** comment.

The tests labeled "Step Three - Nav" now pass after completing this step. The Nav now also properly changes based on the user's authentication. Try logging in as `movie_fan/password` to test it out. Note how your user state is in `App.jsx` and the `Nav` component is able to retrieve it.

## Step Four: Use the provided context in `MovieTable.jsx`

Upon examining the existing code in `MovieTable.jsx`, you may notice a few similarities to the setup of your `Nav.jsx`. This component also uses an `isLoggedIn` variable to determine what's shown to your users. You'll now make some changes to leverage the context provided to this component so that it properly reacts to the state of your user data.

In **MovieTable.jsx**:

1. Import `useContext` and your `UserContext`.
2. In the `MovieTable` function body, use the `useContext` Hook to destructure the `user` variable from `UserContext`.
3. Adjust the `isLoggedIn` variable so that it returns true when the user variable isn't null.

The tests labeled "Step Four - MovieTable" now pass. When logged in, the table in the Movies List now shows a column for movies Liked by the user. You'll implement the Like/Unlike feature in the next step.

## Step Five: Complete the `handleLike()` function in `MoviesView.jsx`

Examine both the `handleLike()` function and JSX `return` of this component. Notice how `MoviesView` passes the function down to the `MovieTable` component through the `onLike` prop. This is how the `Like?` column in the `MovieTable` receives the logic for Liking/Unliking movies. You'll now implement the `handleLike()` function in `MoviesView.jsx` so that your users can successfully Like/Unlike movies.

The `handleLike()` function takes two parameters: `userLiked` and `movieId`. The `movieId` parameter allows your server to identify which movie the user is liking, and `userLiked` is the _current_ status of the movie before changing to Liked or Unliked. For example: if `userLiked` is true, that means the user is 'Unliking' a movie. The database stores the 'Liked' status of movies—that means you'll need to make API requests to your backend server to properly update that data. There are two functions in `MovieService` that make those requests. The service is already imported to the `MoviesView` component for you.

In **MoviesView.jsx**:

1. Use the imported `MovieService` object to call the appropriate functions within the if/else conditions of `handleLike()`. The functions return promises, so you need to handle those properly receiving a successful response or error.
2. On a successful response, call the `getPageData()` function to re-fetch updated data for the page.
3. On error, call the `setNotification()` function to notify the user of the issue. You can see an example of how to use this function in the error handling of the `getPageData()` function. The exact message doesn't matter, just as long as you call `setNotification()`.

The tests labeled "Step Five - MoviesView" now pass. When logged in, you'll now be able to successfully Like/Unlike movies in the table.

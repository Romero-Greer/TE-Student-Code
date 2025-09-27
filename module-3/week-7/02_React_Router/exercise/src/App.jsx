import { useState } from 'react';
import AuthorsView from './views/AuthorsView/AuthorsView';
import BooksView from './views/BooksView/BooksView';
import { BrowserRouter, Routes, Route, NavLink } from 'react-router-dom';
import styles from './App.module.css';
import AuthorDetailsView from './views/AuthorDetailsView/AuthorDetailsView';
import BookDetailsView from './views/BookDetailsView/BookDetailsView';

export default function App() {
  const [view, setView] = useState('');

  return (
    <BrowserRouter>
    <div className={styles.app}>
      <h1 className={styles.header}>🧭 Book Explorer</h1>
      <nav>
        {/* replace these buttons */}
        <NavLink to='/authors'>Authors</NavLink>
        <NavLink to='/books'>Books</NavLink>
        {/*<NavLink to='/author/:authorId'>Author Details</NavLink>
        <NavLink to='/book/:bookId'>Book Details</NavLink>
        {/*<button className={`${styles.link} ${view === 'authors' ? styles.active : '' }`} onClick={() => setView('authors')}>👩‍🏫 Authors</button>
        <button className={`${styles.link} ${view === 'books' ? styles.active : '' }`} onClick={() => setView('books')}>📚 Books</button>
      */}
        </nav>
        <Routes>
          <Route path='/authors' element = {<AuthorsView/>}/>
          <Route path='/books' element = {<BooksView/>}/>
          <Route path='/author/:authorId' element = {<AuthorDetailsView/>} />
          <Route path='/book/:bookId' element = {<BookDetailsView/>} />
        </Routes>
      {/* replace these conditionals */}
      {/*{view === 'authors' && <AuthorsView />}
      {view === 'books' && <BooksView />}
    </div>
    */}
    </div>
    </BrowserRouter>
  );
}

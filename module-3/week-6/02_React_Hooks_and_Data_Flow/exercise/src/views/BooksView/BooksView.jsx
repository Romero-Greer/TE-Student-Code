import styles from './BooksView.module.css';
import BookService from '../../services/BookService';
import BookCard from '../../components/BookCard/BookCard';
import { useState, useEffect } from 'react';

export default function BooksView() {
  const [books, setBooks] = useState([]);
  const [loading, setLoading] = useState(true);
  const [likeCount, setLikeCount] = useState(0);

  useEffect(() => {
    BookService.getBooks()
      .then((data) => {
        console.log('Books API response:', data);
        setBooks(data.books || []);
        setLoading(false);
      })
      .catch((error) => {
        console.error('Failed to fetch books:', error);
        setBooks([]);
        setLoading(false);
      });
  }, []);

  function handleLike(change) {
    setLikeCount((prev) => prev + change);
  }

  if (loading) return <p>Loading...</p>;

  return (
    <>
          <p className={styles.totalCounter}>Total Books: {books.length}</p>
          <p className={styles.likeCounter}>Liked Books: {likeCount}</p>
          <div className={styles.bookList}>
          {books.map((book) => (
          <BookCard key={book.id} book={book} onLike={handleLike}/>
        ))}
          </div>
    </>
  );
}

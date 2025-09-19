import styles from './AuthorsView.module.css';
import BookService from '../../services/BookService';
import AuthorCard from '../../components/AuthorCard/AuthorCard';
import { useState, useEffect } from 'react';

export default function AuthorsView() {

  const [authors, setAuthors] = useState([]);
  const [loading, setLoading] = useState(true);


  useEffect(() => {
    BookService.getAuthors()
      .then((data) => {
        console.log('Authors API response:', data);
        setAuthors(data.authors || []); 
        setLoading(false);
      })
      .catch((error) => {
        console.error('Failed to fetch authors:', error);
        setAuthors([]);
        setLoading(false);
      });
  }, []);

  if (loading) {

    return <p>Loading...</p>;
  }
  return (
  <>
      <p className={styles.authorCounter}>Total Authors: {authors.length}</p>
      <div className={styles.authorList}>
        {authors.map((author) => (
          <AuthorCard key={author.id} author={author} />
        ))}
      </div>
    </>
  );
}

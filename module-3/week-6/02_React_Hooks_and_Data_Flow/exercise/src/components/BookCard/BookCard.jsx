import styles from './BookCard.module.css';

export default function BookCard({book}) {
  const likeText = '🤍 Like';
  const likedText = '❤️ Liked';

  return (
    <article className={styles.bookCard}>
      <img
        className={styles.cover}
        src={`https://teapi.netlify.app${book.coverImage}`}
        alt={book.title}
      />
      <section className={styles.details}>
        <h2 className={styles.title}>{book.title}</h2>
        <p className={styles.overview}>{book.overview}</p>
        <button>
          Click me
        </button>
      </section>
    </article>
  );
}
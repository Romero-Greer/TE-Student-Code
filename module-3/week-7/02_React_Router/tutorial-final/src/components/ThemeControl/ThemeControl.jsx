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

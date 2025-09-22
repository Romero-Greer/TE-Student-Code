import { useEffect, useState } from 'react';
import HotelService from '../../services/HotelService';
import styles from './ReservationForm.module.css';

export default function ReservationForm({ reservation, setReservation, onReservationSubmit }) {
  const [hotels, setHotels] = useState([]);

  function getHotelData() {
    HotelService.getHotels()
      .then((response) => {
        setHotels(response.data);
      })
      .catch((error) => {
        console.log('Error retrieving hotels:', error);
      });
  }

  useEffect(() => {
    getHotelData();
  }, []);

  //TODO: For each field, update the reservation state variable when the user types in new info.
  
  //TODO: Pre-populate the fields, if the reservation object is populated.
  return (
    <form className={styles.reservationForm} onSubmit={onReservationSubmit}>
      <header>Reservation Details</header>
      <section>
        <label>Hotel:</label>
        <select>
          <option value="" disabled>Select a hotel</option>
          {hotels.map((hotel) => (
            <option key={hotel.id} value={hotel.id}>
              {hotel.name}
            </option>
          ))}
        </select>
      </section>
      <section>
        <label>Full Name:</label>
        <input type="text"/>
      </section>
      <section>
        <label>Check-in Date:</label>
        <input type="date"/>
      </section>
      <section>
        <label>Check-out Date:</label>
        <input type="date" />
      </section>
      <section>
        <label>Number of Guests:</label>
        <input type="number" />
      </section>
      <button type="submit">Submit</button>
    </form>
  );
}

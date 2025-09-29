import { useState } from 'react';
import ReservationForm from '../ReservationForm/ReservationForm';
import ReservationService from '../../services/ReservationService';

export default function AddReservation({ onSubmit }) {
  const [reservation, setReservation] = useState(null);

  function handleReservationSubmit(event) {
    event.preventDefault();

    ReservationService.createReservation(reservation)
      .then(() => {
        alert('Reservation created successfully!');
        onSubmit();
      })
      .catch((error) => {
        const message = error.response?.message || error.message;
        console.log('Error creating reservation:', message);
      });
  }

  return (
    <div>
      <h2>Add Reservation</h2>
      <ReservationForm
        reservation={reservation}
        setReservation={setReservation}
        onReservationSubmit={handleReservationSubmit}
      />
    </div>
  );
}

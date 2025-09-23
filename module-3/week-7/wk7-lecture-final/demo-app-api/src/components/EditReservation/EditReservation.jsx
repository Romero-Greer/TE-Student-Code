import { useEffect, useState } from 'react';
import ReservationForm from '../ReservationForm/ReservationForm';
import ReservationService from '../../services/ReservationService';

export default function EditReservation({ reservationId, onSubmit }) {
  const [isLoading, setIsLoading] = useState(false);
  const [reservation, setReservation] = useState(null);

  useEffect(() => {
    setIsLoading(true);
    ReservationService.getReservationById(reservationId)
      .then((response) => {
        setReservation(response.data);
        setIsLoading(false);
      })
      .catch((error) => {
        setIsLoading(false);

        const message = error.response?.message || error.message;
        console.log('Error retrieving reservation:', message);
      });
  }, [reservationId]);

  function handleReservationSubmit(event) {
    event.preventDefault();

    ReservationService.updateReservation(reservationId, reservation)
      .then(() => {
        alert('Reservation updated successfully!');
        onSubmit();
      })
      .catch((error) => {
        const message = error.response?.message || error.message;
        console.log('Error updating reservation:', message);
      });
  }

  return (
    <div>
      <h2>Edit Reservation</h2>
      {isLoading ?
        <p>Loading...</p>
      :
        <ReservationForm
          reservation={reservation}
          setReservation={setReservation}
          onReservationSubmit={handleReservationSubmit}
        />
      }
    </div>
  );
}

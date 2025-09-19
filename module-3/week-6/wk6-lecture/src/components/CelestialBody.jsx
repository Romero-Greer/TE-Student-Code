import styles from './CelestialBody.module.css'

// TODO: Have CelestialBody accept two props: one for the celestial object and another for a 
// function that is invoked upon clicking the button. 

export default function CelestialBody(CelestialBody, onSurvey) {

    // TODO: Call the function that was passed in as a prop
    function handleClick() {
        onSurvey(1);
    }

    // TODO: Display the celestial body data.
    // TODO: Have a button that runs the handleClick() function above.

    return (
        <>
            <div className={styles.card}>
                <h2>{CelestialBody.name}</h2>
                <p>{CelestialBody.distance} light years</p>
                <button onClick={handleClick}Mark Surveyed></button>
            </div>
        </>
    )

}
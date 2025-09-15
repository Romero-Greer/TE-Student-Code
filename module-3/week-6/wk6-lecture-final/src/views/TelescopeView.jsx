import {useEffect, useState} from 'react';
import CelestialBodyService from "../services/CelestialBodyService";
import CelestialBody from '../components/CelestialBody';

export default function TelescopeView() {

    const [celestialBodies, setCelestialBodies] = useState([]);
    const [ surveyedItems, setSurveyedItems] = useState(0);

    // TODO: Implement the use effect to run the function getCelestialBodyData
    useEffect(
        () => {
            getCelestialBodyData();
        }, 
        []
    );

    // TODO: Use the CelestialBodyService to populate the celestialBodies state variable
    function getCelestialBodyData() {
        CelestialBodyService.getCelestialObjects().then(
            (response) => {
                setCelestialBodies(response.data);

                console.log(celestialBodies);
            }
        )
    }

    function handleSurveyItems(surveyCount) {
        setSurveyedItems( surveyedItems + surveyCount );
    }

    return (
        <>
        <section>
            <p>Total Items Detected: {celestialBodies.length}</p>
            <p>Total Items Surveyed: {surveyedItems} </p>
        </section>

        {/* TODO: Temporarily, display the data retrieved from the API */}
        {/* TODO: Make one CelestialBody component per object in the celestialBodies array */}
        <section>
            {
                celestialBodies.map(
                    (celestialObject) => (
                        <CelestialBody key={celestialObject.id} celestialBody={celestialObject} onSurvey={handleSurveyItems}/>
                    )
                )
            }
        </section>


        </>
    )


}
import CatDistributionService from "../services/CatDistributionService";
import styles from './CatProfiles.module.css';

export default function CatProfiles() {

    let cats = [];

    function getCatData() {
        cats = CatDistributionService.getCats();
    }

    getCatData();

    return (
        <>
            <h1>Neighborhood Cats</h1>

            {/* TODO: loop through the cats array and make a div for each cat */}
            {/* TODO: assign the right class attribute to the div and photo. */}
            {
                cats.map(
                    (cat) => (
                        <div key={cat.id} className={styles.card}>
                            <h3>{cat.name}</h3>
                            <p>{cat.weight} lbs</p>
                            <img src={cat.photo} className={styles.photo}></img>
                        </div>
                    )
                )
            }
        </>
    )
}
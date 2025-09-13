let abilities = [];
let spriteImageUrl = '';

document.addEventListener('DOMContentLoaded',
    () => {
        const btn = document.getElementById('submitBtn');
        btn.addEventListener('click', 
            (evt)=> { 
                evt.preventDefault();
                fetchData(); 
            }
        );
    }
    
);


function fetchData() {
    const name = document.getElementById('pokemon').value;
    const url = 'https://pokeapi.co/api/v2/pokemon/' + name;
    axios.get(url).then(
        (response) => {
            abilities = response.data.abilities;
            spriteImageUrl = response.data.sprites.front_default;
            buildSite();
        }
    );
}

function buildSite() {

    const mainContent = document.getElementById('main-content');
    mainContent.textContent = "";
    const image = document.createElement('img');
    image.src = spriteImageUrl

    mainContent.appendChild(image);

    const listOfAbilities = document.createElement('ul');
    abilities.forEach(
        (ability) => {
            const listItem = document.createElement('li');
            listItem.textContent = ability.ability.name;
            listOfAbilities.appendChild(listItem);
        }
    );

    mainContent.appendChild(listOfAbilities);

}
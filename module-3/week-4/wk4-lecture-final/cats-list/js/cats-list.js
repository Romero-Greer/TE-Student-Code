//TODO: Examine the HTML and CSS 

//TODO: Run the server and analyze the response in postman
function displayCats() {

    axios.get('http://127.0.0.1:3000/cats')
    .then((response) => {
      const catsData = response.data[0];
      setPageTitle(catsData);
      setCatsList(catsData);
    })
}

//TODO: Implement this method:
/**
 * setPageTitle:
 * Sets the text for the DOM element with an id of title;
 * @param {object} catsData 
 */
function setPageTitle(catsData) {

    const titleElement = document.getElementById("title");
    titleElement.textContent = catsData.title;
}

//TODO: Implement this method:
/**
 * setCatsList:
 * Builds one table row per cat object.
 * @param {object} catsData 
 */

// CHALLENGE: This code is going to look a bit repetitive, can you encapsulate some
// of this functionality into different functions instead?

function setCatsList(catsData) {

    const tableElement = document.getElementById("cats-list");
    
    catsData.cats.forEach(
        (cat) => {
            const rowElement = document.createElement("tr");

            const nameCell = document.createElement("td");
            nameCell.textContent = cat.name;

            const moodCell = document.createElement("td");
            moodCell.textContent = cat.mood;

            const weightCell = document.createElement("td");
            weightCell.textContent = cat.weight;

            const soundButton = document.createElement("button");
            soundButton.textContent = "Meow"
            soundButton.addEventListener( 'click', () => { playCatSound(cat) } );
            
            const soundCell = document.createElement("td");
            soundCell.appendChild(soundButton);
            

            rowElement.appendChild(nameCell);
            rowElement.appendChild(moodCell);
            rowElement.appendChild(weightCell);
            rowElement.appendChild(soundCell);

            tableElement.appendChild(rowElement);

            const feedButton = document.createElement("button");
            feedButton.textContent = "Feed";
            feedButton.classList.add("hungry");

            // NOTE: using the event object allows us to access the DOM element
            // that triggered the event by using the target attribute:

            feedButton.addEventListener( 'click', (evt) => { markFed(evt.target) } )

            const fedCell = document.createElement("td");
            fedCell.appendChild(feedButton);
            rowElement.appendChild(fedCell);

        }
    );
}

//TODO: Implement this method:
/**
 * markAllFed:
 * For all rows, identifies the Feed Button and change the text to "Fed"
 */
function markAllFed() {
    const allLastColButtons = document.querySelectorAll("#cats-list > tr > td:nth-last-child(1) > button");
    allLastColButtons.forEach(
        (btn) => {
            btn.textContent = 'Fed';
            btn.classList.remove('hungry');
            btn.classList.add('fed');
        }
    )
}

//TODO: Implement this method:
/**
 * playCatSound:
 * When clicked play the respective sound based on the sound attribute of a cat object.
 * @param {object} catObject 
 */
function playCatSound(catObject) {
    alert(catObject.sound);
}

//TODO: Implement this method:
/**
 * markFed:
 * Marks one cat as being fed.
 * @param {object} rowDomElement 
 */

// CHALLENGE: Can you make this button flip back between a Fed and Hungry state?

function markFed(buttonObject) {
    buttonObject.classList.remove("hungry");
    buttonObject.classList.add('fed');
    buttonObject.textContent = 'Fed';
}


document.addEventListener('DOMContentLoaded', () => {

    const fedAllElement = document.getElementById('mark-all-fed-btn');

    fedAllElement.addEventListener('click', () => { markAllFed() } );
  
    displayCats();
  });
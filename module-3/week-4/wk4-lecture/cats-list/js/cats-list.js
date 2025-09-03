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

}

//TODO: Implement this method:
/**
 * markAllFed:
 * For all rows, identifies the Feed Button and change the text to "Fed"
 */
function markAllFed() {

}

//TODO: Implement this method:
/**
 * playCatSound:
 * When clicked play the respective sound based on the sound attribute of a cat object.
 * @param {object} catObject 
 */
function playCatSound(catObject) {

}

//TODO: Implement this method:
/**
 * markFed:
 * Marks one cat as being fed.
 * @param {object} rowDomElement 
 */

// CHALLENGE: Can you make this button flip back between a Fed and Hungry state?

function markFed(buttonObject) {

}


document.addEventListener('DOMContentLoaded', () => {

    const fedAllElement = document.getElementById('mark-all-fed-btn');

    fedAllElement.addEventListener('click', () => { markAllFed() } );
  
    displayCats();
  });
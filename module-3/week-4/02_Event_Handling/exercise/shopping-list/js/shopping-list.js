let allItemsIncomplete = true;
const pageTitle = 'My Shopping List';
const groceries = [
  { id: 1, name: 'Oatmeal', completed: false },
  { id: 2, name: 'Milk', completed: false },
  { id: 3, name: 'Banana', completed: false },
  { id: 4, name: 'Strawberries', completed: false },
  { id: 5, name: 'Lunch Meat', completed: false },
  { id: 6, name: 'Bread', completed: false },
  { id: 7, name: 'Grapes', completed: false },
  { id: 8, name: 'Steak', completed: false },
  { id: 9, name: 'Salad', completed: false },
  { id: 10, name: 'Tea', completed: false }
];

/**
 * This function will get a reference to the title and set its text to the value
 * of the pageTitle variable that was set above.
 */
function setPageTitle() {
  const title = document.getElementById('title');
  title.textContent = pageTitle;
}

/**
 * This function will loop over the array of groceries that was set above and add them to the DOM.
 */
function displayGroceries() {
  const ul = document.getElementById('groceries');
  groceries.forEach((item) => {
    const li = document.createElement('li');
    li.textContent = item.name;

    const checkCircle = document.createElement('i');
    checkCircle.classList.add('far', 'fa-check-circle', 'icon');
    li.appendChild(checkCircle);

    li.addEventListener('click', () => markComplete(li));
    li.addEventListener('dblclick', () => markIncomplete(li));

    ul.appendChild(li);
  });
}

function markComplete(item) {
  if (!item.classList.contains("completed")) {
    item.classList.add("completed");
    const icon = item.querySelector(".icon");
    if (icon) {
      icon.classList.add("completed");
    }
  }
}

function markIncomplete(item) {
  if (item.classList.contains("completed")) {
    item.classList.remove("completed");
    const icon = item.querySelector(".icon");
    if (icon) {
      icon.classList.remove("completed");
    }
  }
}

function toggleAll() {
  const items = document.querySelectorAll("li");
  const toggleButton = document.getElementById("toggleAll");

  if (allItemsIncomplete) {
    items.forEach(item => {
      item.classList.add("completed");
      const icon = item.querySelector(".icon");
      if (icon) {
        icon.classList.add("completed");
      }
    });
    allItemsIncomplete = false;
    toggleButton.innerText = "Mark All Incomplete";
  } else {
    items.forEach(item => {
      item.classList.remove("completed");
      const icon = item.querySelector(".icon");
      if (icon) {
        icon.classList.remove("completed");
      }
    });
    allItemsIncomplete = true;
    toggleButton.innerText = "Mark All Complete";
  }
}

document.addEventListener("DOMContentLoaded", () => {
  setPageTitle();
  displayGroceries();

  const items = document.querySelectorAll("li");
  items.forEach(item => {
    item.addEventListener("click", () => markComplete(item));
    item.addEventListener("dblclick", () => markIncomplete(item));
  });

  const toggleButton = document.getElementById("toggleAll");
  toggleButton.addEventListener("click", toggleAll);
});


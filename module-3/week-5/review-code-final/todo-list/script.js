


document.addEventListener('DOMContentLoaded',
    () => {
        console.log('Everything loaded!');
        const btn = document.getElementById('add-btn');
        btn.addEventListener('click', () => { addItemToList(); } );

    }
);

function addItemToList() {
    const parentList = document.getElementById('to-do-list');

    const listItem = document.createElement('li');

    listItem.textContent = document.getElementById('item').value;

    parentList.appendChild(listItem);

    const field = document.getElementById('item');
    field.value = '';
}
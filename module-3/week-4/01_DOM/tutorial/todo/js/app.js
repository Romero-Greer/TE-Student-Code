document.addEventListener('DOMContentLoaded', function(){
    const todoPandel = document.getElementById('todo-panel');

    const todoLists = [
        {
          id: 1,
          title: 'My Morning Routine',
          toDos: [
            { id: 1, task: 'Wake up', completed: false },
            { id: 2, task: 'Brush Teeth', completed: false },
            { id: 3, task: 'Shower', completed: false },
            { id: 4, task: 'Get Dressed', completed: false },
            { id: 5, task: 'Take care of pets', completed: false },
            { id: 6, task: 'Make morning beverage', completed: false },
            { id: 7, task: 'Eat breakfast', completed: false },
            { id: 8, task: 'Pack lunch', completed: false },
            { id: 9, task: 'Drive to work', completed: false }
          ]
        }
    ];

    console.log(todoLists[0].title);
    console.log(todoLists[0].toDos);

    function addToDoList(todoList) {

    }
})
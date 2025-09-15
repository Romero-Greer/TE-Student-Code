const arrOfValues = [23, 2, 9, 14];

const arrOfCatObjects = [
    { name: 'Fluffball', mood: 'chill', weight: 8, sound: 'meow'},
    { name: 'Rambo', mood: 'diplomatic', weight: 10, sound: 'hey'},
    { name: 'Zoltan', mood: 'unhinged', weight: 9, sound : 'rawr'}
]

function test() {

    // For Each: Basically just a loop
    console.log('FOR EACH:');
    arrOfValues.forEach(
        (x) => console.log(x)
    );

    // For Each: But with objects
    console.log('FOR EACH WITH OBJECTS:');
    arrOfCatObjects.forEach(
        (cat) => console.log(cat.name)
    );

    // Filter, you start out with an array, you end with an array but with items filtered out
    console.log('FILTER:');
    // Create a new array with numbers divisible by 3, from the data in arrOfValues:
    let anotherArray = arrOfValues.filter(
        // if the current value is true, it becomes part of the new array
        (num) => num%3 === 0
    );
    console.log(anotherArray);

    console.log('FILTER WITH OBJECTS:');
    // I want an array that only contains cats under 10 lbs:
    let slimCats = arrOfCatObjects.filter(
        (cat) => cat.weight < 10
    );
    console.log(slimCats);
    
    // Map, you start with an array of x elements, you end with an array containing the exact same number of elements
    // Though each element might be transformed in a certain way:
    
    // make the weight of each cat go up by 2:
    const catsWithMoreWeight = arrOfCatObjects.map(cat => ({
        ...cat,
        weight: cat.weight + 2
    }));
    console.log(catsWithMoreWeight);

    // Reduce: you start with an array, you end with a single thing
    let sum = arrOfValues.reduce(
        (currentNum, total) => total + currentNum,
        100
    );
    console.log(sum);
}

function test2() {

    // The spread operator allows you to easily combine two arrays
    let arr1 = ['apple', 'banana'];
    let arr2 = ['orange'];

    let combinedFruitArray = [...arr1, ...arr2];
    console.log(combinedFruitArray);

    // The spread operator allows you to combine objects
    let empObject= { id: 1, name: "Alice"};
    let empAssignmentObject= {id: 2, department: 'Marketing'};

    let combinedObject= { ...empObject, ...empAssignmentObject};
    console.log(combinedObject);

}
const arrOfValues = [23, 2, 9, 14];

const arrOfCatObjects = [
    { name: 'Fluffball', mood: 'chill', weight: 8, sound: 'meow'},
    { name: 'Rambo', mood: 'diplomatic', weight: 10, sound: 'hey'},
    { name: 'Zoltan', mood: 'unhinged', weight: 9, sound : 'rawr'}
]

function test() {
    console.log('For Each:');
    arrOfValues.forEach(
        (num) => console.log(num)
    );

    console.log('For Each with Objects');
    arrOfCatObjects.forEach(
        (cat) => console.log(cat)
    );

    //Filter, you start out with an array, you end with an array but with iteams filtered out
    console.log('Filter:');
    //Create a bew array with numbers divisible by 3, from the data in arrOfValues:

    let anotherArray = arrOfValues.filter(
        //if the current value is true, it becomes part of the new array
        (num) => num%3 === 0
    );
    console.log(anotherArray);

    console.log('Filter with objects:');
    //I want an array that only contains cats under 10lbs:
    let slimCats = arrOfCatObjects.filter(
        (cat) => cat.weight < 10
        // if you have () => w/o curly braces, whatever is written after is read as that is what is returned.
        // other wise it would be written as () => {
        //  return cat.weight<10; 
        // }    
    );
    console.log(slimCats);


    // Map, you start with an array of x elements, you end with an array containing ...
    //Though each element might be transformed in a certain way:

    // make the weight of each cat go up by 2:
    console.log('Map cats:')
    let fedCats = arrOfCatObjects.map(
        (cat) => ({...cat,
             weight: cat.weight + 2
        }));
    console.log(fedCats);

    // Reduce: you start with an array, you end with a single thing
    let sum = arrOfValues.reduce(
    (currentNum, total) => total + currentNum,
    100
    );
    console.log(sum);
}
// The spread operator allows you to easily combine two arrays
function test2() {
    let arr1 = ['apple', 'banana'];
    let arr2 = ['orange'];

    let combinedFruitArr = [...arr1, ...arr2];
    console.log(combinedFruitArr);


    //The spread operator allows you to also comine objects
    let empObject = {id: 1, name: "Alice"};
    let empAssignmentObject = {id: 2, department: "Marketing"};

    let combinedObject = {...empObject, ...empAssignmentObject};
    console.log(combinedObject);

}
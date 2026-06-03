// ===============================
// Exercise 1 - Basics
// ===============================
console.log("Welcome to the Community Portal");

window.onload = () => {
    alert("Page Loaded Successfully!");
};


// ===============================
// Exercise 2 - Data Types
// ===============================
const eventName = "Community Clean-Up";
const eventDate = "2026-06-15";
let seats = 50;

console.log(`${eventName} on ${eventDate} has ${seats} seats`);

seats--;

console.log("Seats after registration:", seats);


// ===============================
// Event Constructor (Exercise 5)
// ===============================
function Event(name, date, seats, category, image) {
    this.name = name;
    this.date = date;
    this.seats = seats;
    this.category = category;
    this.image = image;
}

Event.prototype.checkAvailability = function () {
    return this.seats > 0;
};


// ===============================
// EVENTS DATA (WITH YOUR IMAGES ADDED)
// ===============================
let events = [
    new Event(
        "Community Clean-Up",
        "2026-06-15",
        10,
        "Community",
        "images/event1.jpg"
    ),
    new Event(
        "Food Festival",
        "2026-08-10",
        25,
        "Food",
        "images/event2.jpg"
    )
];


// ===============================
// Exercise 6 - Arrays
// ===============================
events.push(
    new Event(
        "Yoga Class",
        "2026-09-01",
        15,
        "Community",
        "images/event3.jpeg"
    )
);

let formatted = events.map(e => `Workshop on ${e.name}`);

console.log(formatted);


// ===============================
// Register Function
// ===============================
function registerUser(event) {
    try {
        if (event.seats <= 0) throw new Error("No seats available");

        event.seats--;
        console.log("Registered:", event.name);
        renderEvents();
    } catch (err) {
        console.log(err.message);
    }
}


// ===============================
// Closure Counter
// ===============================
function createCounter(category) {
    let count = 0;
    return function () {
        count++;
        console.log(category + " registrations:", count);
    };
}

const communityCounter = createCounter("Community");


// ===============================
// Filter Function
// ===============================
function filterEventsByCategory(category, callback) {
    let filtered = category === "All"
        ? events
        : events.filter(e => e.category === category);

    callback(filtered);
}


// ===============================
// DOM Elements
// ===============================
const eventList = document.getElementById("eventList");
const eventSelect = document.getElementById("eventSelect");


// ===============================
// Render Events (WITH IMAGES)
// ===============================
function renderEvents(list = events) {
    eventList.innerHTML = "";
    eventSelect.innerHTML = "";

    list.forEach((event, index) => {

        if (!event.checkAvailability()) return;

        const div = document.createElement("div");
        div.className = "event-card";

        div.innerHTML = `
            <img src="${event.image}">
            <h3>${event.name}</h3>
            <p>Date: ${event.date}</p>
            <p>Category: ${event.category}</p>
            <p>Seats: ${event.seats}</p>
            <button onclick="registerUser(events[${index}])">Register</button>
        `;

        eventList.appendChild(div);

        let option = document.createElement("option");
        option.value = index;
        option.textContent = event.name;
        eventSelect.appendChild(option);
    });
}

renderEvents();


// ===============================
// Event Handling
// ===============================
document.getElementById("categoryFilter").onchange = function () {
    filterEventsByCategory(this.value, renderEvents);
};

document.getElementById("searchBox").onkeyup = function () {
    let value = this.value.toLowerCase();

    let filtered = events.filter(e =>
        e.name.toLowerCase().includes(value)
    );

    renderEvents(filtered);
};


// ===============================
// Form Handling
// ===============================
document.getElementById("regForm").addEventListener("submit", function (e) {
    e.preventDefault();

    let form = e.target;

    let name = form.username.value;
    let email = form.email.value;
    let index = form.eventSelect.value;

    if (!name || !email) {
        alert("Please fill all fields");
        return;
    }

    console.log("User Registered:", name, email, events[index].name);

    registerUser(events[index]);
    communityCounter();
});
const users = [
  {
    name: "John Doe",
    age: 30,
    email: "john@example.com",
    country: "USA",
    phoneNumber: 9876677581,
    gender: "Male",
    occupation: "Engineer",
    city: "New York",
    zip: "10001",
    joinedDate: "2023-01-01"
  },
  {
    name: "Jane Smith",
    age: 28,
    email: "jane@example.com",
    country: "Canada",
    phoneNumber: 9123456789,
    gender: "Female",
    occupation: "Designer",
    city: "Toronto",
    zip: "M5H 2N2",
    joinedDate: "2022-06-15"
  }
];

const tableContainer = document.getElementById("tableContainer");
const modal = document.getElementById("modal");
const overlay = document.getElementById("overlay");
const modalContent = document.getElementById("modalContent");
const submitModal = document.getElementById("submitModal");
const closeModal = document.getElementById("closeModal");
const showTableBtn = document.getElementById("showTableBtn");

let currentUserIndex = null;

showTableBtn.addEventListener("click", renderTable);

function renderTable() {
  tableContainer.innerHTML = "";
  const table = document.createElement("table");
  const header = document.createElement("tr");
  const sampleKeys = Object.keys(users[0]);
  sampleKeys.slice(0, 5).forEach(key => {
    const th = document.createElement("th");
    th.textContent = key;
    header.appendChild(th);
  });
  header.innerHTML += "<th>View</th><th>Edit</th>";
  table.appendChild(header);

  users.forEach((user, index) => {
    const row = document.createElement("tr");
    sampleKeys.slice(0, 5).forEach(key => {
      const td = document.createElement("td");
      td.textContent = user[key];
      row.appendChild(td);
    });

    const viewTd = document.createElement("td");
    const viewBtn = document.createElement("button");
    viewBtn.textContent = "View";
    viewBtn.onclick = () => showModal(user);
    viewTd.appendChild(viewBtn);
    row.appendChild(viewTd);

    const editTd = document.createElement("td");
    const editBtn = document.createElement("button");
    editBtn.textContent = "Edit";
    editBtn.onclick = () => editModal(index);
    editTd.appendChild(editBtn);
    row.appendChild(editTd);

    table.appendChild(row);
  });

  tableContainer.appendChild(table);
  showTableBtn.style.display = "none";
}

function showModal(user) {
  modalContent.innerHTML = "";
  Object.entries(user).forEach(([key, value]) => {
    const row = document.createElement("div");
    row.textContent = `${key}: ${value}`;
    modalContent.appendChild(row);
  });
  submitModal.style.display = "none";
  overlay.style.display = "block";
  modal.style.display = "block";
}

function editModal(index) {
  currentUserIndex = index;
  modalContent.innerHTML = "";
  const user = users[index];
  Object.entries(user).forEach(([key, value]) => {
    const row = document.createElement("div");
    const label = document.createElement("label");
    label.textContent = key + ": ";
    const input = document.createElement("input");
    input.type = "text";
    input.name = key;
    input.value = value;
    row.appendChild(label);
    row.appendChild(input);
    modalContent.appendChild(row);
  });
  submitModal.style.display = "inline-block";
  overlay.style.display = "block";
  modal.style.display = "block";
}

submitModal.addEventListener("click", () => {
  const inputs = modalContent.querySelectorAll("input");
  inputs.forEach(input => {
    users[currentUserIndex][input.name] = input.value;
  });
  renderTable();
  modal.style.display = "none";
  overlay.style.display = "none";
});

closeModal.addEventListener("click", () => {
  modal.style.display = "none";
  overlay.style.display = "none";
});

overlay.addEventListener("click", () => {
  modal.style.display = "none";
  overlay.style.display = "none";
}); 

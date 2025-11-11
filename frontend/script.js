const form = document.getElementById("studentForm");
const tableBody = document.querySelector("#studentTable tbody");

let students = JSON.parse(localStorage.getItem("students")) || [];

function renderStudents() {
  tableBody.innerHTML = "";
  students.forEach((s, index) => {
    const row = `
      <tr>
        <td>${s.id}</td>
        <td>${s.name}</td>
        <td>${s.course}</td>
        <td><button onclick="deleteStudent(${index})">Delete</button></td>
      </tr>`;
    tableBody.innerHTML += row;
  });
}

form.addEventListener("submit", (e) => {
  e.preventDefault();
  const id = document.getElementById("studentId").value;
  const name = document.getElementById("studentName").value;
  const course = document.getElementById("studentCourse").value;

  if (id && name && course) {
    students.push({ id, name, course });
    localStorage.setItem("students", JSON.stringify(students));
    renderStudents();
    form.reset();
  }
});

function deleteStudent(index) {
  students.splice(index, 1);
  localStorage.setItem("students", JSON.stringify(students));
  renderStudents();
}

renderStudents();

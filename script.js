function analyzeText(){

let text =
document.getElementById("text").value;

let words =
text.trim().split(/\s+/).length;

let chars =
text.length;

let lines =
text.split("\n").length;

document.getElementById("result").innerHTML=
`
📄 Lines: ${lines}<br>
📝 Words: ${words}<br>
🔤 Characters: ${chars}
`;
}
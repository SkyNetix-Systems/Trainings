const topics = ["HTML", "CSS", "React"];
function TopicList() {
 return <ul>{topics.map(topic => <li key={topic}>{topic}</li>)}</ul>;
}

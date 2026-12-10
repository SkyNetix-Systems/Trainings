const courses = [{id:1,title:"HTML"},{id:2,title:"CSS"}];
function App() {
 return <main>{courses.map(course => <CourseCard key={course.id} title={course.title} />)}</main>;
}

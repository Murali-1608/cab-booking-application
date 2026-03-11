import { Link } from "react-router-dom";
import Navbar from "../components/Navbar";

function AdminDashboard(){

    return(

        <div>

            <Navbar/>

            <div style={{marginTop:"100px",textAlign:"center"}}>

                <h1>Admin Dashboard</h1>

                <br/>

                <Link to="/drivers">
                    <button>View Drivers</button>
                </Link>

                <br/><br/>

                <Link to="/add-driver">
                    <button>Add Driver</button>
                </Link>

                <br/><br/>

                <Link to="/ride-monitor">
                    <button>Monitor Rides</button>
                </Link>

            </div>

        </div>

    )

}

export default AdminDashboard
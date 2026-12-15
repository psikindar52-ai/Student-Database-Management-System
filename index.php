
<?php
///%%%%%%%%%%%%%%%%%%%%%%%%%% Database Configuration %%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%
$host = "localhost";
$user = "root";
$pass = "";
$dbname = "student_databas";

///################################ Create Database Connection ############################
$conn = new mysqli($host, $user, $pass, $dbname);

if ($conn->connect_error) {
    die("Database connection failed: " . $conn->connect_error);
}

///############################# Initialize Feild ##########################################
$searched = false;
$searchedId = "";

/// $$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$ Handle Search Request $$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$
if (isset($_GET['Student_id']) && trim($_GET['Student_id']) !== '') {

    $searched = true;
    $searchedId = trim($_GET['Student_id']);

    ///%%%%%%%%%%%%%%%%%%%%%%%%%% Prepare & Execute Query %%%%%%%%%%%%%%%%%%%%%%%%%%
    $stmt = $conn->prepare(
        "SELECT Student_id, Name, DOB, PhoneNo, Area
         FROM student_record
         WHERE Student_id = ?"
    );

    $stmt->bind_param("s", $searchedId);
    $stmt->execute();

    /// ############################ Fetch Student Record ##############################
    $result = $stmt->get_result();
    $student = $result->fetch_assoc();

    $stmt->close();
}

///################################## Close Database Connection #############################
$conn->close();
?>

<!DOCTYPE html>
<html lang="en">

<head>
    <!-- *************************** Page Metadata **************************************** -->
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Students Database</title>

    <style>
        /************************* Base Page Layout *************************************/
        body {
            font-family: "Segoe UI", Arial, sans-serif;
            background: #EFF6FF;
            color: #1E293B;
            display: flex;
            justify-content: center;
            align-items: flex-start;
            min-height: 100vh;
            margin: 0;
            padding: 48px 16px;
        }

        /*%%%%%%%%%%%%%%%%%%%%%%%%%% Main Card Container %%%%%%%%%%%%%%%%%%%%%%%%%%%%%%*/
        .card {
            background: #FFFFFF;
            border: 1px solid #DBEAFE;
            padding: 28px 30px;
            border-radius: 16px;
            box-shadow: 0 8px 25px rgba(30, 58, 138, 0.12);
            width: 100%;
            max-width: 520px;
        }

        h2 {
            color: #172554;
            margin: 0 0 18px;
        }

        /*$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$ Search Form Controls $$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$*/
        form {
            display: flex;
            gap: 10px;
            margin-bottom: 22px;
        }

        input[type="text"] {
            flex: 1;
            padding: 11px 14px;
            font-size: 15px;
            color: #1E293B;
            background: #F8FAFC;
            border: 1px solid #CBD5E1;
            border-radius: 8px;
        }

        input[type="text"]:focus {
            outline: 2px solid #60A5FA;
        }

        button {
            padding: 11px 22px;
            font-size: 15px;
            font-weight: 600;
            background: #2563EB;
            color: #FFFFFF;
            border: none;
            border-radius: 8px;
            cursor: pointer;
        }

        button:hover {
            background: #1D4ED8;
        }

        /****************************** Student Result Table ***********************************/
        .result-box {
            background: #EFF6FF;
            border: 1px solid #BFDBFE;
            border-radius: 10px;
            overflow: hidden;
        }

        table {
            width: 100%;
            border-collapse: collapse;
        }

        th, td {
            text-align: left;
            padding: 12px 14px;
            border-bottom: 1px solid #DBEAFE;
        }

        th {
            width: 35%;
            color: #1E3A8A;
            background: #DBEAFE;
        }

        td {
            color: #334155;
            background: #FFFFFF;
        }

        tr:last-child th,
        tr:last-child td {
            border-bottom: none;
        }

        /*%%%%%%%%%%%%%%%%%%%%%%%%%% Not Found Alert Message %%%%%%%%%%%%%%%%%%%%%%%%%%*/
        .message {
            padding: 12px 14px;
            background: #FEE2E2;
            border: 1px solid #FCA5A5;
            border-radius: 8px;
            color: #991B1B;
            font-weight: 600;
        }

    </style>

</head>

<body>

<!--@@@@@@@@@@@@@@@@@@@@@@@@@@ Student Search Card @@@@@@@@@@@@@@@@@@@@@@@@@@@-->
<div class="card">

    <h2>Students Database </h2>

    <h3> Search </h3>

    <!-- @@@@@@@@@@@@@@@@@@@@@@@@@@ Search Input Form @@@@@@@@@@@@@@@@@@@@@@@@@@-->
    <form method="GET" action="">

        <input
            type="text"
            name="Student_id"
            placeholder="Enter Student ID"
            value="<?php echo htmlspecialchars($searchedId); ?>"
            required
        >

        <button type="submit">Search</button>

    </form>

    <!--  @@@@@@@@@@@@@@@@@@@@@@ Search Result Output @@@@@@@@@@@@@@@@@@@@@@@@@@@@@ -->
    <?php if ($searched): ?>

        <?php if ($student): ?>

            <div class="result-box">

                <table>

                    <tr>
                        <th>Student ID</th>
                        <td><?php echo htmlspecialchars($student['Student_id']); ?></td>
                    </tr>

                    <tr>
                        <th>Name</th>
                        <td><?php echo htmlspecialchars($student['Name']); ?></td>
                    </tr>

                    <tr>
                        <th>DOB</th>
                        <td><?php echo htmlspecialchars($student['DOB']); ?></td>
                    </tr>

                    <tr>
                        <th>Phone No</th>
                        <td><?php echo htmlspecialchars($student['PhoneNo']); ?></td>
                    </tr>

                    <tr>
                        <th>Area</th>
                        <td><?php echo htmlspecialchars($student['Area']); ?></td>
                    </tr>

                </table>

            </div>

        <?php else: ?>

            <!-- %%%%%%%%%%%%%%%%%%%%%%%%%% Empty Search Notice %%%%%%%%%%%%%%%%%%%%% -->
            <p class="message">
                Student not found with ID:
                <?php echo htmlspecialchars($searchedId); ?>
            </p>

        <?php endif; ?>

    <?php endif; ?>

</div>

</body>
</html>

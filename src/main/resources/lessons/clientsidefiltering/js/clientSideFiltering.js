var dataFetched = false;

function selectUser() {

    var newEmployeeID = $("#UserSelect").val();
    document.getElementById("employeeRecord").textContent = document.getElementById(newEmployeeID).textContent;
}

function fetchUserData() {
    if (!dataFetched) {
        dataFetched = true;
        ajaxFunction(document.getElementById("userID").value);
    }
}

function ajaxFunction(userId) {
    $.get("clientSideFiltering/salaries?userId=" + userId, function (result, status) {
        // Use DOM methods to set validated text, not innerHTML with untrusted strings.
        // Example: create elements and set .textContent for each value.
        // See fix description for more details.
        var table = document.createElement('table');
        table.border = '1';
        table.width = '90%';
        table.align = 'center';

        var headerRow = document.createElement('tr');
        var headers = ['UserID', 'First Name', 'Last Name', 'SSN', 'Salary'];
        headers.forEach(function(header) {
            var th = document.createElement('td');
            th.textContent = header;
            headerRow.appendChild(th);
        });
        table.appendChild(headerRow);

        for (var i = 0; i < result.length; i++) {
            var row = document.createElement('tr');
            row.id = result[i].UserID;

            var tdUserID = document.createElement('td');
            tdUserID.textContent = result[i].UserID;
            row.appendChild(tdUserID);

            var tdFirstName = document.createElement('td');
            tdFirstName.textContent = result[i].FirstName;
            row.appendChild(tdFirstName);

            var tdLastName = document.createElement('td');
            tdLastName.textContent = result[i].LastName;
            row.appendChild(tdLastName);

            var tdSSN = document.createElement('td');
            tdSSN.textContent = result[i].SSN;
            row.appendChild(tdSSN);

            var tdSalary = document.createElement('td');
            tdSalary.textContent = result[i].Salary;
            row.appendChild(tdSalary);

            table.appendChild(row);
        }

        var newdiv = document.createElement("div");
        newdiv.appendChild(table);
        var container = document.getElementById("hiddenEmployeeRecords");
        container.appendChild(newdiv);
    });
}
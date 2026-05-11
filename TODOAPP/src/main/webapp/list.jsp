<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.*, model.Task" %>

<!DOCTYPE html>
<html>
<head>
    <title>Task List</title>

    <!-- Bootstrap -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">

    <style>
        #editModal {
            display: none;
            position: fixed;
            top: 0;
            left: 0;
            width: 100%;
            height: 100%;
            background: rgba(0,0,0,0.5);
        }

        #editModal .modal-content {
            background: white;
            width: 300px;
            margin: 100px auto;
            padding: 20px;
            border-radius: 10px;
        }
    </style>
</head>

<body class="bg-light">

<div class="container mt-5">
    <div class="card shadow p-4">

        <h2 class="text-center mb-4">📋 Task List</h2>

        <!-- 🔍 SEARCH -->
        <form action="task" method="get" class="d-flex mb-3">
            <input type="hidden" name="action" value="search">

            <input type="text" name="keyword" class="form-control me-2" placeholder="Search tasks...">

            <button class="btn btn-primary">Search</button>

            <a href="task" class="btn btn-secondary ms-2">Reset</a>
        </form>

        <a href="index.jsp" class="btn btn-secondary mb-3">← Back</a>

        <%
        List<Task> tasks = (List<Task>) request.getAttribute("tasks");

        if(tasks != null){
            for(Task t : tasks){
        %>

        <!-- TASK ITEM -->
        <div class="d-flex justify-content-between align-items-center border rounded p-3 mb-3 shadow-sm">

            <div>
                <% if(t.isStatus()){ %>
                    <span class="text-decoration-line-through text-success">
                        <%= t.getTitle() %>
                    </span>
                <% } else { %>
                    <%= t.getTitle() %>
                <% } %>
            </div>

            <div>
                <!-- ✏️ EDIT BUTTON -->
                <button class="btn btn-warning btn-sm me-2"
                        onclick="openEdit(<%=t.getId()%>, '<%=t.getTitle()%>')">
                    Edit
                </button>

                <!-- ✅ DONE -->
                <% if(!t.isStatus()){ %>
                    <a href="task?action=done&id=<%=t.getId()%>" class="btn btn-success btn-sm">Done</a>
                <% } %>

                <!-- ❌ DELETE -->
                <a href="task?action=delete&id=<%=t.getId()%>"
                   class="btn btn-danger btn-sm"
                   onclick="return confirm('Delete this task?');">
                   Delete
                </a>
            </div>

        </div>

        <%
            }
        } else {
        %>

        <p>No tasks found.</p>

        <%
        }
        %>

    </div>
</div>

<!-- ✏️ EDIT MODAL -->
<div id="editModal">
    <div class="modal-content">

        <h4>Edit Task</h4>

        <form action="task" method="post">
            <input type="hidden" name="action" value="edit">
            <input type="hidden" id="editId" name="id">

            <input type="text" id="editTitle" name="title" class="form-control mb-2">

            <button class="btn btn-success">Save</button>
            <button type="button" onclick="closeEdit()" class="btn btn-secondary">Cancel</button>
        </form>

    </div>
</div>

<!-- JS -->
<script>
function openEdit(id, title) {
    document.getElementById("editModal").style.display = "block";
    document.getElementById("editId").value = id;
    document.getElementById("editTitle").value = title;
}

function closeEdit() {
    document.getElementById("editModal").style.display = "none";
}
</script>

</body>
</html>
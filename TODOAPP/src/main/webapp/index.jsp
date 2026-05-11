<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Todo App</title>

    <!-- Bootstrap CDN -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body class="bg-light">

<div class="container mt-5">
    <div class="card shadow p-4">

        <h2 class="text-center mb-4">📝 Todo App</h2>

        <form action="task" method="post" class="d-flex">
            <input type="text" name="title" class="form-control me-2" placeholder="Enter task..." required>
            <button class="btn btn-primary">Add</button>
        </form>

        <div class="text-center mt-3">
            <a href="task" class="btn btn-outline-secondary">View Tasks</a>
        </div>

    </div>
</div>

</body>
</html>
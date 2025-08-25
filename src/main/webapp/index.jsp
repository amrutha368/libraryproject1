<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Library Portal</title>
  <style>
    body{font-family: Arial, sans-serif; margin: 24px;}
    .card{border: 1px solid #ddd; padding: 16px; border-radius: 8px; max-width: 720px;}
    input,button{padding:8px; margin:4px 0;}
    table{border-collapse: collapse; width:100%; margin-top:12px;}
    th,td{border:1px solid #ddd; padding:8px; text-align:left;}
    th{background:#f4f4f4;}
    .ok{color:green;}
    .err{color:#b00020;}
  </style>
</head>
<body>
  <div class="card">
    <h2>📚 Library Portal</h2>
    <form method="post" action="books">
      <label>Title</label><br/>
      <input type="text" name="title" required /><br/>
      <label>Author</label><br/>
      <input type="text" name="author" required /><br/>
      <button type="submit">Add Book</button>
    </form>
    <hr/>
    <h3>Books</h3>
    <div id="list">
      <jsp:include page="books"/>
    </div>
  </div>
</body>
</html>

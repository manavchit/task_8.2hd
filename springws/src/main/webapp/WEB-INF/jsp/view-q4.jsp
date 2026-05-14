
<html>
<body>

<h2>Q4 - Date Before</h2>

<div>${message}</div><br/><br/>

<form action="/q4" method="post">
  <label for="date">Enter a date (yyyy-MM-dd):</label><br>
  <input type="text" id="date" name="date"><br>

  <label for="days">Days before:</label><br>
  <input type="number" id="days" name="days"><br>

  <label for="result">Expected date before:</label><br>
  <input type="text" id="result" name="result"><br><br>   

  <input type="submit" value="Submit">
</form> 

</body>
</html>
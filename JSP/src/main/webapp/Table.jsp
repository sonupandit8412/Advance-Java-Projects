
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Demo on table</title>
</head>
<body bgcolor=yellow text=green>
     <table border=10px >
     <%for(int i=1; i<=100; i++){ %>
       <tr>
       <td>5</td><td>x</td><td><%=i%></td>
       <td>=</td>
       <td><%=5*i%></td>
       </tr>
     <%} %>
     </table>
</body>
</html>
/* Create a dataset in the temporary WORK library */
data work.sales;
  input Region $ Revenue Cost;
  Profit = Revenue - Cost;
  if Profit > 0 then Status = "Profitable";
  else Status = "Loss";
  datalines;
North 5000 3200
South 4100 4500
East  6200 4800
West  3900 3100
;
run;

/* Summarize numeric variables by status */
proc means data=work.sales mean sum min max;
  class Status;
  var Revenue Cost Profit;
run;

/* Print the dataset */
proc print data=work.sales;
  title "Regional Sales Summary";
run;

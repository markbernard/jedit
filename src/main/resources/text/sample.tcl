set name "Alice"
set score 88

# Always brace expressions passed to [expr]
set bonus 7
set total [expr {$score + $bonus}]

if {$total >= 90} {
    puts "$name passed with distinction ($total)"
} elseif {$total >= 60} {
    puts "$name passed ($total)"
} else {
    puts "$name did not pass ($total)"
}

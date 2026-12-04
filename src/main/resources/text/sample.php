<?php
// 1. Variables and Data Types
$name = "Alex";
$age = 28;
$isMember = true;

// 2. Indexed and Associative Arrays
$skills = ["PHP", "HTML", "MySQL"];
$user = [
    "role" => "Developer",
    "city" => "Ottawa"
];

// 3. Function with Type Hints (PHP 7+)
function greetUser(string $userName, string $role): string {
    return "Hello, " . htmlspecialchars($userName) . "! Role: " . htmlspecialchars($role);
}
?>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Sample PHP Page</title>
</head>
<body>
    <h1><?php echo greetUser($name, $user["role"]); ?></h1>

    <!-- 4. Conditional Logic -->
    <?php if ($isMember): ?>
        <p>Status: Active Member</p>
    <?php else: ?>
        <p>Status: Guest</p>
    <?php endif; ?>

    <!-- 5. Looping through an Array -->
    <h2>Skills:</h2>
    <ul>
        <?php foreach ($skills as $skill): ?>
            <li><?php echo $skill; ?></li>
        <?php endforeach; ?>
    </ul>
</body>
</html>

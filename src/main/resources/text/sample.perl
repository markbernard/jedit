#!/usr/bin/env perl
use strict;
use warnings;

# Scalars (single values)
my $name = "Alice";
my $age  = 30;

# Arrays (ordered lists)
my @languages = ("Perl", "Python", "Bash");
push @languages, "Rust"; # Add an item to the end

# Hashes (key-value pairs)
my %user_roles = (
    Alice => "Admin",
    Bob   => "Editor",
);

print "Hello, $name! You are $age years old.\n";
print "Role: $user_roles{$name}\n\n";

# Looping through an array
print "Known languages:\n";
foreach my $lang (@languages) {
    print "- $lang\n";
}

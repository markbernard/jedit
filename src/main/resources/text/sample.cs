using System;
using System.Collections.Generic;

namespace SampleApp {
    // 1. Define a simple class
    public class TaskItem {
        public string Title { get; set; }
        public bool IsComplete { get; set; }

        public TaskItem(string title) {
            Title = title;
            IsComplete = false;
        }

        public void Display() {
            string status = IsComplete ? "[X]" : "[ ]";
            Console.WriteLine($"{status} {Title}");
        }
    }

    // 2. Main program entry point
    class Program {
        static void Main(string[] args) {
            // Variables & Collections
            List<TaskItem> tasks = new List<TaskItem> {
                new TaskItem("Learn C# syntax"),
                new TaskItem("Build a console app")
            };

            // User Input
            Console.Write("Enter a new task: ");
            string userInput = Console.ReadLine();

            // Conditional check
            if (!string.IsNullOrWhiteSpace(userInput)) {
                tasks.Add(new TaskItem(userInput));
            }

            // Mark the first task as complete
            tasks[0].IsComplete = true;

            // Loop through and display items
            Console.WriteLine("\nYour To-Do List:");
            foreach (var task in tasks) {
                task.Display();
            }
        }
    }
}

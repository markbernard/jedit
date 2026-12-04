Module Program
    Public Class Form1
        Private Sub btnSubmit_Click(sender As Object, e As EventArgs) Handles btnSubmit.Click
            Dim inputText As String = txtInput.Text
    
            If String.IsNullOrWhiteSpace(inputText) Then
                MessageBox.Show("Please enter some text first.", "Input Required", MessageBoxButtons.OK, MessageBoxIcon.Warning)
            Else
                lblOutput.Text = "You entered: " & inputText
            End If
        End Sub
    End Class

    Sub Main()
        ' Declare variables
        Dim userName As String
        Dim userAge As Integer

        ' Get user input
        Console.Write("Enter your name: ")
        userName = Console.ReadLine()

        Console.Write("Enter your age: ")
        userAge = Convert.ToInt32(Console.ReadLine())

        ' Output result
        Console.WriteLine($"Hello, {userName}! Next year you will be {userAge + 1}.")
        Console.ReadLine() ' Keeps the console window open
    End Sub

    Function GetLetterGrade(score As Integer) As String
        Select Case score
            Case Is >= 90
                Return "A"
            Case 80 To 89
                Return "B"
            Case 70 To 79
                Return "C"
            Case 60 To 69
                Return "D"
            Case Else
                Return "F"
        End Select
    End Function

    Sub LoopExamples()
        ' Loop through a list of strings
        Dim fruits As New List(Of String) From {"Apple", "Banana", "Cherry"}
        
        For Each fruit As String In fruits
            Console.WriteLine("Fruit: " & fruit)
        Next
    
        ' Count from 1 to 5
        For i As Integer = 1 To 5
            Console.WriteLine("Count: " & i)
        Next
    End Sub
End Module

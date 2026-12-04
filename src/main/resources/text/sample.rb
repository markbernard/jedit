class TaskManager
  def initialize(owner)
    @owner = owner
    @tasks = []
  end

  def add_task(title, priority = :normal)
    @tasks << { title: title, priority: priority, completed: false }
  end

  def complete_task(index)
    @tasks[index][:completed] = true if @tasks[index]
  end

  def list_tasks
    puts "Tasks for #{@owner}:"
    @tasks.each_with_index do |task, i|
      status = task[:completed] ? "[x]" : "[ ]"
      puts "#{i + 1}. #{status} #{task[:title]} (#{task[:priority]})"
    end
  end
end

# Usage example
manager = TaskManager.new("Alex")
manager.add_task("Review pull requests", :high)
manager.add_task("Update documentation")
manager.complete_task(0)
manager.list_tasks

# Compiler and flags
CXX      := g++
CXXFLAGS := -Wall -Wextra -std=c++17 -g

# Target executable name
TARGET   := app

# Automatically find all .cpp files and generate corresponding .o file names
SRCS     := $(wildcard *.cpp)
OBJS     := $(SRCS:.cpp=.o)

# Default target (runs when you just type `make`)
all: $(TARGET)

# Link object files into the final executable
$(TARGET): $(OBJS)
    $(CXX) $(CXXFLAGS) -o $@ $^

# Compile source files into object files
%.o: %.cpp
    $(CXX) $(CXXFLAGS) -c $< -o $@

# Clean up build artifacts
clean:
    rm -f $(OBJS) $(TARGET)

# Declare targets that aren't actual files
.PHONY: all clean

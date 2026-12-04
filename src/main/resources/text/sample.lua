-- 1. Variables (use 'local' for local scope; default is global)
local playerName = "Alex"
local health = 100
local isAlive = true

-- 2. Tables (Lua's main data structure; array indexing starts at 1)
local inventory = { "Sword", "Shield", "Health Potion" }
local stats = {
    strength = 15,
    agility = 12
}

-- 3. Functions
local function takeDamage(currentHealth, amount)
    local newHealth = currentHealth - amount
    if newHealth <= 0 then
        return 0, false -- Lua functions can return multiple values
    else
        return newHealth, true
    end
end

-- 4. Execution & Conditionals
print("Player: " .. playerName) -- '..' concatenates strings

health, isAlive = takeDamage(health, 35)

if isAlive then
    print("Remaining health: " .. health)
else
    print(playerName .. " has been defeated.")
end

-- 5. Loops
print("\nInventory items:")
for index, item in ipairs(inventory) do -- ipairs iterates over sequential lists
    print(index .. ": " .. item)
end

print("\nPlayer stats:")
for key, value in pairs(stats) do -- pairs iterates over key-value dictionaries
    print(key .. " = " .. value)
end

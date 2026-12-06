def area_rectangle(l, b, h):
    return l * b * h

def area_triangle(l, b):
    return (l * b) * 0.5

def area_cube(l):
    return L * L * L


# --- Rectangle ---
print("--- Rectangle ---")
l = float(input("Enter length (l): "))
b = float(input("Enter breadth (b): "))
h = float(input("Enter height (h): "))
print(f"Area of Rectangle = {area_rectangle(l, b, h):.2f}\n")

# --- Triangle ---
print("--- Triangle ---")
base = float(input("Enter length/base (l): "))
height = float(input("Enter breadth/height (b): "))
print(f"Area of Triangle = {area_triangle(base, height):.2f}\n")

# --- Cube ---
print("--- Cube ---")
side = float(input("Enter side (L): "))
print(f"Area/Volume of Cube = {area_cube(side):.2f}")

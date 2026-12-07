def main():
    print("Hello from production-api!")


def main():
    print("Hello from production-api!")


# This condition checks whether this Python file is being executed directly
# or imported into another Python file.
#
# If executed directly, __name__ will be "__main__".
# If imported, __name__ will contain the module name.
#
# This ensures that main() runs only when this file is executed directly.

if __name__ == "__main__":
    main()


# Direct function call (not recommended for reusable modules).
# Uncomment this line only if you want main() to execute even when
# this file is imported by another Python file.

# main()

_count = 0


def reset_call_count():
    global _count
    _count = 0


def print_method(method_name):
    global _count
    if _count > 0:
        print()
        print()
    print(f"Method Name: {method_name}()\n")
    _count += 1
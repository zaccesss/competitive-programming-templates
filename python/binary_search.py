from collections.abc import Sequence


def lower_bound(values: Sequence[int], target: int) -> int:
    """Return the first index whose value is not less than target.

    The result is len(values) when every value is smaller, so it is always
    a valid insertion point that keeps the sequence sorted.
    """
    low, high = 0, len(values)
    # half-open range [low, high): high starts past the end so an empty
    # sequence and a target larger than everything need no special case
    while low < high:
        mid = (low + high) // 2
        if values[mid] < target:
            low = mid + 1
        else:
            high = mid
    return low


def contains(values: Sequence[int], target: int) -> bool:
    index = lower_bound(values, target)
    return index < len(values) and values[index] == target


def main() -> None:
    values = [4, 11, 19, 23, 30, 42, 47, 56, 63, 71, 85, 90, 97]
    assert lower_bound(values, 4) == 0
    assert lower_bound(values, 23) == 3
    assert lower_bound(values, 24) == 4
    assert lower_bound(values, 100) == len(values)
    assert lower_bound([], 1) == 0
    assert contains(values, 90)
    assert not contains(values, 5)
    print("binary search checks passed")


if __name__ == "__main__":
    main()

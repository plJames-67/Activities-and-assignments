class Node:
    def __init__ (self, v):
        self.value = v
        self.left = None
        self.right = None

def PreOrder_traversal(root):
    temp = root
    if temp is None:
        return
    print(temp.value)
    if temp.left is not None:
        PreOrder_traversal(temp.left)
    if temp.right is not None:
        PreOrder_traversal(temp.right)

def InOrder_traversal(root):
    temp = root
    if temp is None:
        return
    InOrder_traversal(temp.left)
    print(temp.value)
    InOrder_traversal(temp.right)

def PostOrder_traversal(root):
    temp = root
    if temp is None:
        return
    PostOrder_traversal(temp.left)
    PostOrder_traversal(temp.right)
    print(temp.value,)
    

if __name__ == "__main__":
    root = Node(10)
    root.left = Node(5)
    root.right = Node(15)
    root.left.left = Node(2)
    root.left.right = Node(7)
    root.right.left = Node(12)
    root.right.right = Node(20)

    print("Preorder traversal:") 
    PreOrder_traversal(root)
    print("\nInorder traversal:") 
    InOrder_traversal(root)
    print("\nPostorder traversal:") 
    PostOrder_traversal(root)

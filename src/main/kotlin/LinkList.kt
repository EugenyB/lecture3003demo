class LinkList {
    var head: Node? = null
    var tail: Node? = null
    var size: Int = 0

    fun isEmpty(): Boolean {
        return size == 0
    }

    fun addFirst(data: Int) {
        val node = Node(data, head)
        head = node
        if (tail == null) tail = node
        size++
    }

    fun addLast(data: Int) {
        val node = Node(data)
        if (isEmpty()) head = node
        else tail!!.next = node
        tail = node
        size++
    }

    fun print() {
        var node = head
        while (node != null) {
            print("${node.data} ")
            node = node.next
        }
        println()
    }

    fun removeFirst() : Int {
        if (isEmpty()) throw RuntimeException("List is empty")
        val data = head!!.data
        head = head!!.next
        size--
        if (isEmpty()) tail = null
        return data
    }

    fun removeLast() : Int {
        if (isEmpty()) throw RuntimeException("List is empty")
        if (head == tail) return removeFirst()
        var node = head
        while (node!!.next != tail) node = node.next
        val data = tail!!.data
        tail = node
        tail!!.next = null
        size--
        return data
    }

    fun remove(value: Int) : Boolean {
        if (isEmpty()) return false
        if (head!!.data == value) {
            removeFirst()
            return true
        }
        var node = head
        while (node != null) {
            if (node.data == value) {
                if (node == tail) {
                    removeLast()
                    return true
                }
                node.data = node.next!!.data
                node.next = node.next!!.next
                size--
                return true
            }
            node = node.next
        }
        return false
    }

    fun contains(value: Int) : Boolean {
        var node = head
        while (node != null) {
            if (node.data == value) return true
            node = node.next
        }
        return false
    }

    fun sum() : Int {
        var sum = 0
        var node = head
        while (node != null) {
            sum += node.data
            node = node.next
        }
        return sum
    }

    fun min() : Int? {
        if (isEmpty()) return null
        var min = head!!.data
        var node = head
        while (node != null) {
            if (node.data < min) min = node.data
            node = node.next
        }
        return min
    }

    fun clear() {
        head = null
        tail = null
        size = 0
    }

    fun max() : Int? {
        if (isEmpty()) return null
        var max = head!!.data
        var node = head
        while (node != null) {
            if (node.data > max) max = node.data
            node = node.next
        }
        return max
    }

    fun reverse() {
        var prev: Node? = null
        var curr: Node? = head
        while (curr != null) {
            val next = curr.next
            curr.next = prev
            prev = curr
            curr = next
        }
        head = prev
    }
}
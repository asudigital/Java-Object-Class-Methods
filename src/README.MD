🧩 Your statement:

“If 2 objects are equal, first compiler checks the equals() method and then the hashCode() method.”

👉 That’s not exactly correct — it’s actually the other way around when we’re talking about how hash-based collections (like HashSet, HashMap) work.

Let’s unpack this clearly in simple language + example 👇

🧠 Step 1: Compiler does nothing special

Neither the compiler nor JVM automatically “checks” equality between two objects.

Equality checks happen:

When you explicitly call a.equals(b), or

When collections (like HashSet, HashMap, etc.) internally check whether two elements are the same.

So, it’s runtime logic, not compiler logic.

🧱 Step 2: How HashSet or HashMap checks for duplicates

When you add or search for an element in a hash-based collection,
it uses hashCode first, then equals.

Let’s say:

Student s1 = new Student(1, "Asutosh");
Student s2 = new Student(1, "Asutosh");

Set<Student> set = new HashSet<>();
set.add(s1);
set.add(s2);

🧩 Step-by-step process inside HashSet
🟩 Step 1: Compute hashCode()

HashSet calls s2.hashCode() to decide which bucket to check.

If the hash code doesn’t match any existing bucket → Java knows it’s a different object immediately (no need to call equals() yet).

🟩 Step 2: If hashCode is same → call equals()

If another object with the same hash code already exists in that bucket,
HashSet then calls:

s2.equals(existingObject)


to verify if they are truly equal.

🟩 Step 3: If equals() returns true → duplicate, don’t add

Otherwise → add it as a new element.

✅ So the correct order is:

hashCode() → then → equals()

🧠 Step 3: Why this order?

Because hashCode() is very fast — it gives a quick integer value.
Using it first helps the collection narrow down where to look.

equals() can be more expensive, since it might compare multiple fields (like id, name, etc.),
so Java only calls it when hash codes match.

🧩 Step 4: Summary Table
Step	Method	Purpose
1️⃣	hashCode()	Finds the bucket (group of possible matches)
2️⃣	equals()	Checks if the objects are truly equal

✅ If hashCode() is different → Java never calls equals().
✅ If hashCode() is same → then Java calls equals() to confirm equality.
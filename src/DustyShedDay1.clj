(ns DustyShedDay1
  (:require
   [Utils :refer [read-ints]]))

(def ids (read-ints "src/input/day1.txt"))

(def freqs (frequencies ids))

(->> freqs
     (sort-by val >)
     (take 3)
     (mapv key)
     (apply *))

(->> freqs
     (sort-by val <)
     (take 3)
     (mapv key)
     (apply *))

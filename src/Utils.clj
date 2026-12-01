(ns Utils
  (:require
   [clojure.java.io :as io]))

(defn read-file [filepath]
  (with-open [rdr (io/reader filepath)]
    (vec (line-seq rdr))))

(defn read-ints [filepath]
  (mapv Integer/parseInt (read-file filepath)))

(ns aoc.util
    (:require [clojure.java.io :as io]))

(defn input [day]
      (slurp (io/resource (format "inputs/day%02d.txt" day))))

(defn example [day]
  (slurp (io/resource (format "inputs/example%02d.txt" day))))
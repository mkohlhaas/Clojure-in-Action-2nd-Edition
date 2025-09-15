(ns clj-in-act.ch3.reader
  (:import java.util.UUID))

(defn guid [four-letters-four-digits]
  (java.util.UUID/fromString
    (str four-letters-four-digits "-1000-413f-8a7a-f11c6a9c4036")))

#_(guid "abcd1234")
;=> #uuid "abcd1234-1000-413f-8a7a-f11c6a9c4036"

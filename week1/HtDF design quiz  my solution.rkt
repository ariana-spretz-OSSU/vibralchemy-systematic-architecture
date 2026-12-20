;; The first three lines of this file were inserted by DrRacket. They record metadata
;; about the language level of this file in a form that our tools can easily process.
#reader(lib "htdp-beginner-reader.ss" "lang")((modname |HtDF design quiz  my solution|) (read-case-sensitive #t) (teachpacks ()) (htdp-settings #(#t constructor repeating-decimal #f #t none #f () #f)))
;; PROBLEM:

;; Design a function that consumes two images and produces true if the first is larger than the second.

;; Image -> Boolean
;; produce true if first image is larger than the second image or both images are equal size

(check-expect (larger-img? (square 50 "solid" "slateblue") (square 40 "solid" "red")) true)
(check-expect (larger-img? (circle 60 "solid" "darkgreen") (square 80 "solid" "lightmagenta")) false)
(check-expect (larger-img? (square 50 "solid" "darkgrey") (square 50 "solid" "lightyellow")) true)

; (define (larger-img? img) false)

; (define (larger-img? img))
;   (...img)

(define (larger-img? img1 img2)
  (and
    (> (image-width (img1) (image-width(img2)))
    (> (image-height (img1) (image-height(img2)))))))

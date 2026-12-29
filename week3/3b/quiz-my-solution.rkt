;; The first three lines of this file were inserted by DrRacket. They record metadata
;; about the language level of this file in a form that our tools can easily process.
#reader(lib "htdp-beginner-reader.ss" "lang")((modname quiz-my-solution) (read-case-sensitive #t) (teachpacks ()) (htdp-settings #(#t constructor repeating-decimal #f #t none #f () #f)))
;; simple-text-editor-starter.rkt

;; PROBLEM:
;;
;; Design a World Program with Compound Data. You can be as creative as you like, but keep it simple. Above all, follow the recipes!
;; You must also stay within the scope of the first part of the course. Do not use language features we have not seen in the videos.
;; Remember, your peers are going to be grading you. If you use features they have never seen your grade will probably suffer.
;;
;; If you need inspiration, you can choose to create a simple text editor, like a Google search bar, as demonstrated in the video below.
;; Another idea is a program that allows you to click on a spot on the screen to create a flower, which then grows over time.
;; If you click again the first flower is replaced by a new one at the new position.
;;
;; You should do all your design work in DrRacket. Following the step-by-step recipe in DrRacket will help you be sure that you have
;; a quality solution.
;;
;; Note that if you paste in images from DrRacket, they will not show up in the EdX assessment tool. Instead, define all of your images
;; using image primitives (rectangle, circle, etc.).
;;
;; can:
;; - type key
;; - backspace to delete
;; - move cursor left and right
;; - insert text wherever you want

(require 2htdp/image)
(require 2htdp/universe)

;; A simple editor

;; Constants
;; =========

(define WIDTH 300)
(define HEIGHT 20)
(define WIN-WIDTH 600)
(define WIN-HEIGHT 300)

(define TEXT-BOX (overlay (rectangle 320 34 "outline" "darkgray")
                          (rectangle 320 34 "solid" "white")))
(define MTS
  (overlay TEXT-BOX
           (place-image (circle 90 "solid" "midnightblue") 500 80
                        (rectangle WIN-WIDTH WIN-HEIGHT "solid" "darkslateblue"))))

(define CURSOR (rectangle 2 14 "solid" "red"))

(define TEXT-SIZE 14)
(define TEXT-COLOUR "black")

;; Data Definitions
;; ================

(define-struct editor (pre post))
;; Editor is (make-editor String String)
;; interp. pre is the text before the cursor, post is the text after
(define E0 (make-editor "" ""))
(define E1 (make-editor "a" ""))
(define E2 (make-editor "" "b"))

#;
(define (fn-for-editor e)
  (... (editor-pre e)
       (editor-post e)))

;; Template rules used:
;;  - compound: 2 fields

;; ==========
;; Functions:
;; ==========

;; Editor -> Editor
;; start the world with (main (make-editor "" ""))

(define (main e)
  (big-bang e                            ; Editor
            (to-draw   render)           ; Editor -> Image
            (on-key  handle-key)))       ; Editor Integer Integer KeyEvent -> Editor

;; Editor -> Image
;; render the editor image at appropriate place on MTS 
(check-expect (render (make-editor "hello" "world"))
              (place-image/align (beside (text "hello" TEXT-SIZE TEXT-COLOUR)
                                         CURSOR
                                         (text "world" TEXT-SIZE TEXT-COLOUR))
                                 150
                                 (/ WIN-HEIGHT 2)
                                 "left"
                                 "middle"
                                 MTS))
              
;(define (render e) MTS) ;stub

;<use template from Editor>

(define (render e)
  (place-image/align (beside (text (editor-pre e) TEXT-SIZE TEXT-COLOUR)
                             CURSOR
                             (text (editor-post e) TEXT-SIZE TEXT-COLOUR))
                     150                 
                     (/ WIN-HEIGHT 2)    
                     "left"
                     "middle"
                     MTS))


;; Editor KeyEvent -> Editor
;; - when you type, characters should be inserted on the left side of the cursor wherever you want
;; - when you press the left and right arrow keys, the cursor should move accordingly  
;; - when you press backspace (or delete on a mac), the last character on the left of the cursors should be deleted

;; Editor KeyEvent -> Editor
;; handle key events to insert text, move cursor left/right, or delete before cursor
(check-expect (handle-key (make-editor "hel" "lo") " ")     (make-editor "hel " "lo"))
(check-expect (handle-key (make-editor "hel" "lo") "a")     (make-editor "hela" "lo"))
(check-expect (handle-key (make-editor "" "")      "h")     (make-editor "h" ""))
(check-expect (handle-key (make-editor "abc" "")   "9")     (make-editor "abc9" ""))
(check-expect (handle-key (make-editor "ab" "cd")  "left")  (cursor-left  (make-editor "ab" "cd")))
(check-expect (handle-key (make-editor "ab" "cd")  "right") (cursor-right (make-editor "ab" "cd")))
(check-expect (handle-key (make-editor "ab" "cd")  "\b")    (backspace    (make-editor "ab" "cd")))
(check-expect (handle-key (make-editor "ab" "cd")  "up")    (make-editor "ab" "cd"))

;(define (handle-key e ke) e) ; stub

; <template from KeyEvent>

(define (handle-key e ke)
  (cond [(key=? ke "up")    e]
        [(key=? ke "down")  e]
        [(key=? ke "left")  (cursor-left e)]
        [(key=? ke "right") (cursor-right e)]
        [(key=? ke "shift") e]
        [(key=? ke "rshift") e]
        [(key=? ke "\r")    e]
        [(key=? ke "\t")    e]
        [(key=? ke "\b")    (backspace e)]
        [(= (string-length ke) 1)
         (make-editor (string-append (editor-pre e) ke)
                      (editor-post e))]
        [else e]))


;; Editor -> Editor
;; move cursor one character to the left if pre is non-empty
(check-expect (cursor-left (make-editor "ab" "cd")) (make-editor "a" "bcd"))
(check-expect (cursor-left (make-editor "" "cd"))   (make-editor "" "cd"))

;(define (cursor-left e) e) ; stub

; <template from Editor>

(define (cursor-left e)
  (if (> (string-length (editor-pre e)) 0)
      (make-editor (substring (editor-pre e) 0 (- (string-length (editor-pre e)) 1))
                   (string-append (substring (editor-pre e) (- (string-length (editor-pre e)) 1))
                                  (editor-post e)))
      e))


;; Editor -> Editor
;; move cursor one character to the right if post is non-empty
(check-expect (cursor-right (make-editor "ab" "cd")) (make-editor "abc" "d"))
(check-expect (cursor-right (make-editor "ab" ""))   (make-editor "ab" ""))

;(define (cursor-right e) e) ; stub

; <template from Editor>

(define (cursor-right e)
  (if (> (string-length (editor-post e)) 0)
      (make-editor (string-append (editor-pre e) (substring (editor-post e) 0 1))
                   (substring (editor-post e) 1))
      e))


;; Editor -> Editor
;; delete the last character before the cursor if pre is non-empty
(check-expect (backspace (make-editor "ab" "cd")) (make-editor "a" "cd"))
(check-expect (backspace (make-editor "" "cd"))   (make-editor "" "cd"))

;(define (backspace e) e) ; stub

; <template from Editor>

(define (backspace e)
  (if (> (string-length (editor-pre e)) 0)
      (make-editor (substring (editor-pre e) 0 (- (string-length (editor-pre e)) 1))
                   (editor-post e))
      e))
